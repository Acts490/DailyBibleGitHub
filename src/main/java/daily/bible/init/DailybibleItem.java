package daily.bible.init;

import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class DailybibleItem extends Item {
    public DailybibleItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient) {
            String[] verses = {
                    "Genesis 1:1 - In the beginning God created the heavens and the earth.",
                    "Jeremiah 29:11 - For I know the thoughts that I think toward you, says the Lord, thoughts of peace and not of evil, to give you a future and a hope.",
                    "John 3:16 - For God so loved the world that He gave His only begotten Son, that whoever believes in Him should not perish but have everlasting life.",
                    "Romans 8:28 - And we know that all things work together for good to those who love God, to those who are the called according to His purpose.",
                    "Philippians 4:13 - I can do all things through Christ who strengthens me.",
                    "Psalm 23:1 - The Lord is my shepherd; I shall not want.",
                    "Isaiah 40:31 - But those who wait on the Lord Shall renew their strength; They shall mount up with wings like eagles, They shall run and not be weary, They shall walk and not faint.",
                    "Proverbs 3:5-6 - Trust in the Lord with all your heart, And lean not on your own understanding; In all your ways acknowledge Him, And He shall direct your paths.",
                    "Joshua 1:9 - Have I not commanded you? Be strong and of good courage; do not be afraid, nor be dismayed, for the Lord your God is with you wherever you go.",
                    "Matthew 11:28-30 - Come to Me, all you who labor and are heavy laden, and I will give you rest. Take My yoke upon you and learn from Me, for I am gentle and lowly in heart, and you will find rest for your souls. For My yoke is easy and My burden is light.",
                    "Matthew 11:27 - All things have been delivered to Me by My Father, and no one knows the Son except the Father. Nor does anyone know the Father except the Son, and the one to whom the son wills to reveal Him.",
                    "Matthew 7:21-23 - Not everyone who says to Me, ‘Lord, Lord,’ will enter the kingdom of heaven, but the one who does the will of My Father who is in heaven will enter. Many will say to Me on that day, ‘Lord, Lord, did we not prophesy in Your name, and in Your name cast out demons, and in Your name perform many miracles? And then I will declare to them, I never knew you; leave Me, you who practice lawlessness.",
                    "Nahum 1:7 - The Lord is good, A stronghold in the day of trouble, And He knows those who take refuge in Him.",
                    "Matthew 5:16 - Let your light so shine before men, that they may see your good works and glorify your Father in heaven.",
                    "Proverbs 31:30 - Charm is deceitful and beauty is passing, But a woman who fears the Lord, she shall be praised.",
                    "Matthew 16:24 - Then Jesus said to His disciples, “If anyone desires to come after Me, let him deny himself, and take up his cross, and follow Me.",
                    "Luke 1:49 - For He who is mighty has done great things for me, And holy is His name.",
                    "Acts 20:35 - I have shown you in every way, by laboring like this, that you must support the weak. And remember the words of the Lord Jesus, that He said, ‘It is more blessed to give than to receive.",
                    "Hebrews 12:1 - Therefore we also, since we are surrounded by so great a cloud of witnesses, let us lay aside every weight, and the sin which so easily ensnares us, and let us run with endurance the race that is set before us,",
                    "Romans 12:12 - rejoicing in hope, patient in tribulation, continuing steadfastly in prayer;",
                    "Matthew 6:33 - But seek first the kingdom of God and His righteousness, and all these things shall be added to you.",
                    "1 Thessalonians 5:16-18 - Rejoice always, pray without ceasing, in everything give thanks; for this is the will of God in Christ Jesus for you.",
                    "Psalms 119:105 - Your word is a lamp to my feet And a light to my path.",
                    "1 Peter 5:8 - Be sober, be vigilant; because your adversary the devil walks about like a roaring lion, seeking whom he may devour.",
                    "Psalms 84:5 - Blessed is the man whose strength is in You, Whose heart is set on pilgrimage."

            };

            long day = world.getTimeOfDay() / 24000;
            String verse = verses[(int) (day % verses.length)];

            user.sendMessage(Text.literal("§6Daily Verse: §f" + verse), false);

            // Particles
            ServerWorld serverWorld = (ServerWorld) world;
            serverWorld.spawnParticles(
                    ParticleTypes.TOTEM_OF_UNDYING, // nice golden swirl effect
                    user.getX(), user.getBodyY(1.0), user.getZ(),
                    20,       // count
                    0.5, 1.0, 0.5, // spread (x, y, z)
                    0.1        // speed
            );

            // Play sound
            world.playSound(
                    null,
                    user.getBlockPos(),
                    net.minecraft.sound.SoundEvents.ENTITY_PLAYER_LEVELUP,
                    net.minecraft.sound.SoundCategory.PLAYERS,
                    1.0F,
                    1.0F
            );
        }

        return ActionResult.SUCCESS; // ✅ just return the enum constant
     }
}
