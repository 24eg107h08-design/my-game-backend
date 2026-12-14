package com.apexvelocity.config;

import com.apexvelocity.model.*;
import com.apexvelocity.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("!test")
public class DataInitializer {
    @Bean
    CommandLineRunner seedCatalogData(
            RoleRepository roleRepo,
            VehicleRepository vehicleRepo,
            TrackRepository trackRepo,
            AchievementRepository achievementRepo,
            RewardRepository rewardRepo) {
        return args -> {
            if (roleRepo.findByName("ROLE_USER").isEmpty()) {
                roleRepo.save(new Role("ROLE_USER", "Standard player role"));
            }
            if (roleRepo.findByName("ROLE_ADMIN").isEmpty()) {
                roleRepo.save(new Role("ROLE_ADMIN", "Administrator role"));
            }

            if (vehicleRepo.count() == 0) {
                vehicleRepo.saveAll(List.of(
                        vehicle("sports-falcon", "Falcon GT-R", Vehicle.Category.SPORTS, 0, 420, 265, 8.2, 8.6, 8.4, 1380, 100, 1, "#ef4444", "Balanced starter sports coupe with crisp cornering."),
                        vehicle("sports-spectre", "Spectre RS", Vehicle.Category.SPORTS, 18000, 510, 285, 8.7, 8.9, 8.8, 1320, 110, 2, "#3b82f6", "Track-tuned sports chassis with agile weight transfer."),
                        vehicle("super-valkyrie", "Valkyrie V12", Vehicle.Category.SUPER, 45000, 780, 345, 9.4, 9.1, 9.2, 1290, 130, 3, "#f59e0b", "Mid-engine aerodynamic supercar built for apex speed."),
                        vehicle("super-hyperion", "Hyperion Apex", Vehicle.Category.SUPER, 85000, 960, 380, 9.8, 9.4, 9.5, 1220, 150, 5, "#06b6d4", "Carbon-monocoque flagship hypercar."),
                        vehicle("suv-titan", "Titan X-Trail", Vehicle.Category.SUV, 22000, 460, 225, 7.1, 7.2, 7.5, 2240, 115, 1, "#10b981", "High-clearance all-terrain performance SUV."),
                        vehicle("truck-boulder", "Boulder Hauler 4x4", Vehicle.Category.TRUCK, 26000, 540, 210, 6.8, 6.5, 7.0, 2750, 125, 2, "#f97316", "Heavy-duty off-road racing truck with extreme impact resistance."),
                        vehicle("ev-volt", "Volt Pulse EV", Vehicle.Category.ELECTRIC, 34000, 680, 295, 9.7, 8.8, 8.9, 1780, 140, 2, "#8b5cf6", "Instant-torque dual-motor electric AWD racer."),
                        vehicle("muscle-viper", "Ironfang V8", Vehicle.Category.MUSCLE, 24000, 640, 275, 8.6, 7.4, 7.6, 1650, 120, 1, "#dc2626", "Supercharged American muscle with drift-happy rear tires."),
                        vehicle("formula-apex", "Apex F1-Zero", Vehicle.Category.FORMULA, 120000, 1020, 395, 9.9, 9.9, 9.9, 798, 160, 6, "#e11d48", "Open-wheel downforce monster engineered for lap records.")
                ));
            }

            if (trackRepo.count() == 0) {
                trackRepo.saveAll(List.of(
                        track("modern-city", "Metro Skyline Circuit", "Modern City", 4.2, 3, Track.Difficulty.EASY, 1, "Glass skyscrapers, bridges, traffic signals, and wide boulevards."),
                        track("highway", "Transcontinental Express", "Highway", 6.5, 2, Track.Difficulty.EASY, 1, "High-speed multi-lane expressway with tunnels and heavy traffic."),
                        track("desert", "Red Canyon Mirage", "Desert", 5.1, 3, Track.Difficulty.MEDIUM, 2, "Sun-baked desert highway through arches, fuel stations, and sand dunes."),
                        track("snow-mountains", "Alpine Frost Peak", "Snow Mountains", 4.8, 3, Track.Difficulty.HARD, 3, "Icy switchbacks, snow tunnels, and low-grip mountain bridges."),
                        track("forest", "Emerald Timberland", "Forest", 4.6, 3, Track.Difficulty.MEDIUM, 2, "Winding woodland roads with dappled sunlight and wooden bridges."),
                        track("beach-road", "Sunset Coastline", "Beach Road", 5.0, 3, Track.Difficulty.EASY, 1, "Palm-lined oceanfront highway with coastal boardwalks."),
                        track("industrial-area", "Foundry Dockyards", "Industrial Area", 3.9, 3, Track.Difficulty.MEDIUM, 3, "Tight technical corners around refineries, cranes, and shipping containers."),
                        track("countryside", "Meadow Valley Loop", "Countryside", 4.7, 3, Track.Difficulty.MEDIUM, 2, "Rolling hills, stone bridges, barns, and scenic bends."),
                        track("night-city", "Neon Midnight Bay", "Night City", 4.5, 3, Track.Difficulty.EXTREME, 4, "Neon-drenched midnight metropolis with rain-slicked reflections.")
                ));
            }

            if (achievementRepo.count() == 0) {
                achievementRepo.saveAll(List.of(
                        achievement("first-win", "First Win", "Win your very first race in any competitive mode.", "RACING", 1, 1000, 500, "trophy"),
                        achievement("100-races", "100 Races", "Complete 100 races across all game modes.", "CAREER", 100, 15000, 5000, "flag"),
                        achievement("drift-master", "Drift Master", "Accumulate 50,000 total drift points.", "SKILL", 50000, 3500, 1500, "flame"),
                        achievement("speed-demon", "Speed Demon", "Reach 350 KM/H on any track.", "SKILL", 350, 2500, 1200, "zap"),
                        achievement("collector", "Collector", "Own at least 5 vehicles in your garage.", "GARAGE", 5, 5000, 2000, "car"),
                        achievement("mp-champion", "Multiplayer Champion", "Win 10 online multiplayer races.", "MULTIPLAYER", 10, 7500, 3000, "crown")
                ));
            }

            if (rewardRepo.count() == 0) {
                rewardRepo.saveAll(List.of(
                        reward("daily-day-1", "Starter Boost", Reward.RewardType.COINS, "1000", "Day 1 login bonus: 1,000 Coins"),
                        reward("daily-day-2", "XP Surge", Reward.RewardType.XP, "500", "Day 2 login bonus: 500 XP"),
                        reward("daily-day-3", "Nitro Pack", Reward.RewardType.COINS, "2500", "Day 3 login bonus: 2,500 Coins"),
                        reward("daily-day-4", "Carbon Wrap Skin", Reward.RewardType.SKIN, "carbon-weave", "Day 4 exclusive Carbon Weave vinyl wrap"),
                        reward("daily-day-5", "Pro Purse", Reward.RewardType.COINS, "5000", "Day 5 login bonus: 5,000 Coins"),
                        reward("daily-day-6", "Mystery Crate", Reward.RewardType.MYSTERY_BOX, "epic-box", "Day 6 Mystery Box with random coins, XP, or skin"),
                        reward("daily-day-7", "Champion Bonus Car", Reward.RewardType.VEHICLE, "muscle-viper", "Day 7 Streak Reward: Ironfang V8 or 24,000 Coins")
                ));
            }
        };
    }

    private Vehicle vehicle(String code, String name, Vehicle.Category cat, long price, int hp, int topSpeed, double accel, double handling, double braking, int weightKg, int nitro, int stage, String color, String desc) {
        Vehicle v = new Vehicle();
        v.setCode(code); v.setName(name); v.setCategory(cat); v.setPrice(price);
        v.setHorsepower(hp); v.setTopSpeed(topSpeed); v.setAcceleration(accel);
        v.setHandling(handling); v.setBraking(braking); v.setWeightKg(weightKg);
        v.setNitroCapacity(nitro); v.setUnlockCareerStage(stage);
        v.setPrimaryColor(color); v.setDescription(desc);
        return v;
    }

    private Track track(String code, String name, String env, double len, int laps, Track.Difficulty diff, int stage, String desc) {
        Track t = new Track();
        t.setCode(code); t.setName(name); t.setEnvironment(env); t.setLengthKm(len);
        t.setLapsDefault(laps); t.setDifficulty(diff); t.setUnlockCareerStage(stage); t.setDescription(desc);
        return t;
    }

    private Achievement achievement(String code, String title, String desc, String cat, int target, long coins, long xp, String icon) {
        Achievement a = new Achievement();
        a.setCode(code); a.setTitle(title); a.setDescription(desc); a.setCategory(cat);
        a.setTargetValue(target); a.setRewardCoins(coins); a.setRewardXp(xp); a.setBadgeIcon(icon);
        return a;
    }

    private Reward reward(String code, String name, Reward.RewardType type, String val, String desc) {
        Reward r = new Reward();
        r.setCode(code); r.setName(name); r.setRewardType(type); r.setRewardValue(val); r.setDescription(desc);
        return r;
    }
}
