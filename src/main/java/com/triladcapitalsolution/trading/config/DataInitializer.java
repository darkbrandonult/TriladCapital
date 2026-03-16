package com.triladcapitalsolution.trading.config;

import com.triladcapitalsolution.trading.domain.*;
import com.triladcapitalsolution.trading.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Runs once on startup - seeds the database with a default admin, a regular user, and realistic trading data
// Only active when NOT running in "test" profile - prevents polluting the in-memory test DB
@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private BidListRepository bidListRepository;
    @Autowired private TradeRepository tradeRepository;
    @Autowired private CurvePointRepository curvePointRepository;
    @Autowired private RatingRepository ratingRepository;
    @Autowired private RuleNameRepository ruleNameRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedBidLists();
        seedTrades();
        seedCurvePoints();
        seedRatings();
        seedRuleNames();
    }

    private void seedUsers() {
        // Skip seeding if users already exist - prevents duplicates on restart
        if (userRepository.count() > 0) return;

        User admin = new User();
        admin.setUsername("admin");
        // Password: Admin@1234 - evaluator login for full access
        admin.setPassword(passwordEncoder.encode("Admin@1234"));
        admin.setFullname("System Administrator");
        admin.setRole(Role.ROLE_ADMIN.name());
        userRepository.save(admin);

        User trader = new User();
        trader.setUsername("jdupont");
        // Password: Trader@2024 - standard user with ROLE_USER
        trader.setPassword(passwordEncoder.encode("Trader@2024"));
        trader.setFullname("Jean Dupont");
        trader.setRole(Role.ROLE_USER.name());
        userRepository.save(trader);

        User analyst = new User();
        analyst.setUsername("smartinez");
        analyst.setPassword(passwordEncoder.encode("Analyst@2024"));
        analyst.setFullname("Sofia Martinez");
        analyst.setRole(Role.ROLE_USER.name());
        userRepository.save(analyst);

        System.out.println("✓ Users seeded: admin / jdupont / smartinez");
    }

    private void seedBidLists() {
        if (bidListRepository.count() > 0) return;

        // Realistic bid entries for government bonds and corporate paper
        BidList b1 = new BidList();
        b1.setAccount("ACC-FR-001");
        b1.setType("Government Bond");
        b1.setBidQuantity(150000.0);
        b1.setAskQuantity(145000.0);
        b1.setBid(98.75);
        b1.setAsk(99.10);
        b1.setBenchmark("OAT 10Y");
        b1.setSecurity("FR0013131877");
        b1.setStatus("OPEN");
        b1.setTrader("jdupont");
        b1.setBook("BOOK-GOV-01");
        b1.setCreationDate(LocalDateTime.now().minusDays(3));
        bidListRepository.save(b1);

        BidList b2 = new BidList();
        b2.setAccount("ACC-DE-002");
        b2.setType("Corporate Bond");
        b2.setBidQuantity(80000.0);
        b2.setAskQuantity(75000.0);
        b2.setBid(101.50);
        b2.setAsk(101.85);
        b2.setBenchmark("Bund 5Y");
        b2.setSecurity("DE000A1EWWW0");
        b2.setStatus("OPEN");
        b2.setTrader("smartinez");
        b2.setBook("BOOK-CORP-02");
        b2.setCreationDate(LocalDateTime.now().minusDays(1));
        bidListRepository.save(b2);

        BidList b3 = new BidList();
        b3.setAccount("ACC-US-003");
        b3.setType("Treasury Note");
        b3.setBidQuantity(500000.0);
        b3.setAskQuantity(490000.0);
        b3.setBid(99.20);
        b3.setAsk(99.45);
        b3.setBenchmark("UST 2Y");
        b3.setSecurity("US912828YK08");
        b3.setStatus("PENDING");
        b3.setTrader("jdupont");
        b3.setBook("BOOK-TREAS-01");
        b3.setCreationDate(LocalDateTime.now());
        bidListRepository.save(b3);

        System.out.println("✓ BidLists seeded: 3 entries");
    }

    private void seedTrades() {
        if (tradeRepository.count() > 0) return;

        Trade t1 = new Trade();
        t1.setAccount("ACC-FR-001");
        t1.setType("BUY");
        t1.setBuyQuantity(100000.0);
        t1.setBuyPrice(98.50);
        t1.setSecurity("FR0013131877");
        t1.setStatus("EXECUTED");
        t1.setTrader("jdupont");
        t1.setBenchmark("OAT 10Y");
        t1.setBook("BOOK-GOV-01");
        t1.setTradeDate(LocalDateTime.now().minusDays(5));
        t1.setCreationDate(LocalDateTime.now().minusDays(5));
        tradeRepository.save(t1);

        Trade t2 = new Trade();
        t2.setAccount("ACC-DE-002");
        t2.setType("SELL");
        t2.setSellQuantity(50000.0);
        t2.setSellPrice(101.70);
        t2.setSecurity("DE000A1EWWW0");
        t2.setStatus("EXECUTED");
        t2.setTrader("smartinez");
        t2.setBenchmark("Bund 5Y");
        t2.setBook("BOOK-CORP-02");
        t2.setTradeDate(LocalDateTime.now().minusDays(2));
        t2.setCreationDate(LocalDateTime.now().minusDays(2));
        tradeRepository.save(t2);

        Trade t3 = new Trade();
        t3.setAccount("ACC-US-003");
        t3.setType("BUY");
        t3.setBuyQuantity(200000.0);
        t3.setBuyPrice(99.15);
        t3.setSecurity("US912828YK08");
        t3.setStatus("PENDING");
        t3.setTrader("jdupont");
        t3.setBenchmark("UST 2Y");
        t3.setBook("BOOK-TREAS-01");
        t3.setTradeDate(LocalDateTime.now());
        t3.setCreationDate(LocalDateTime.now());
        tradeRepository.save(t3);

        System.out.println("✓ Trades seeded: 3 entries");
    }

    private void seedCurvePoints() {
        if (curvePointRepository.count() > 0) return;

        // Yield curve data points: curveId 1 = EUR swap curve, curveId 2 = USD swap curve
        double[][] eurCurve = {{1, 3.15}, {2, 3.40}, {5, 3.65}, {10, 3.80}, {30, 3.95}};
        for (double[] point : eurCurve) {
            CurvePoint cp = new CurvePoint();
            cp.setCurveId(1);
            cp.setTerm(point[0]);
            cp.setValue(point[1]);
            cp.setAsOfDate(LocalDateTime.now());
            cp.setCreationDate(LocalDateTime.now());
            curvePointRepository.save(cp);
        }

        double[][] usdCurve = {{1, 4.80}, {2, 4.60}, {5, 4.45}, {10, 4.30}, {30, 4.25}};
        for (double[] point : usdCurve) {
            CurvePoint cp = new CurvePoint();
            cp.setCurveId(2);
            cp.setTerm(point[0]);
            cp.setValue(point[1]);
            cp.setAsOfDate(LocalDateTime.now());
            cp.setCreationDate(LocalDateTime.now());
            curvePointRepository.save(cp);
        }

        System.out.println("✓ CurvePoints seeded: EUR and USD swap curves (10 points)");
    }

    private void seedRatings() {
        if (ratingRepository.count() > 0) return;

        // Realistic credit ratings for sovereign and corporate issuers
        String[][] ratings = {
            {"Aaa", "AAA", "AAA"},   // top-grade sovereign
            {"Aa1", "AA+", "AA+"},   // France sovereign
            {"A1",  "A+",  "A+"},    // strong corporate
            {"Baa1","BBB+","BBB+"},  // investment grade corp
            {"Ba1", "BB+", "BB+"}    // high-yield / speculative
        };

        for (int i = 0; i < ratings.length; i++) {
            Rating r = new Rating();
            r.setMoodysRating(ratings[i][0]);
            r.setSandPRating(ratings[i][1]);
            r.setFitchRating(ratings[i][2]);
            r.setOrderNumber(i + 1);
            ratingRepository.save(r);
        }

        System.out.println("✓ Ratings seeded: 5 entries (Aaa→Ba1)");
    }

    private void seedRuleNames() {
        if (ruleNameRepository.count() > 0) return;

        // Trading rules that govern bid acceptance and trade validation
        RuleName r1 = new RuleName();
        r1.setName("MAX_BID_QUANTITY");
        r1.setDescription("Reject bids exceeding the maximum allowed notional for the account tier");
        r1.setJson("{\"maxQuantity\": 1000000, \"currency\": \"EUR\"}");
        r1.setTemplate("bid_quantity_check");
        r1.setSqlStr("SELECT account FROM bidlist WHERE bid_quantity > :max");
        r1.setSqlPart("bid_quantity > :max");
        ruleNameRepository.save(r1);

        RuleName r2 = new RuleName();
        r2.setName("MIN_RATING_INVESTMENT");
        r2.setDescription("Only allow trades on securities rated Baa3/BBB- or above");
        r2.setJson("{\"minOrderNumber\": 4, \"ratingAgency\": \"ALL\"}");
        r2.setTemplate("rating_filter");
        r2.setSqlStr("SELECT * FROM rating WHERE order_number <= :minRating");
        r2.setSqlPart("order_number <= :minRating");
        ruleNameRepository.save(r2);

        RuleName r3 = new RuleName();
        r3.setName("SPREAD_ALERT");
        r3.setDescription("Flag bids where ask-bid spread exceeds 50 basis points");
        r3.setJson("{\"maxSpreadBps\": 50}");
        r3.setTemplate("spread_check");
        r3.setSqlStr("SELECT * FROM bidlist WHERE (ask - bid) * 100 > :maxSpread");
        r3.setSqlPart("(ask - bid) * 100 > :maxSpread");
        ruleNameRepository.save(r3);

        System.out.println("✓ RuleNames seeded: 3 trading rules");
    }
}
