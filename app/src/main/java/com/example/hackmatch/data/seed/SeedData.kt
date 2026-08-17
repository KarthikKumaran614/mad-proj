package com.example.hackmatch.data.seed

import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.data.model.User

object SeedData {

    val users = listOf(
        User(
            id = 2, name = "Aarav Mehta", email = "aarav@mit.edu", password = "pass",
            college = "MIT", year = "Junior",
            bio = "Full-stack dev obsessed with building slick UIs. Love React + Node. Won 3 hackathons last year 🏆",
            skills = "React,Node.js,TypeScript,Figma,MongoDB",
            github = "github.com/aaravmehta", linkedin = "linkedin.com/in/aarav",
            lookingFor = "Backend wizard and a designer to complement my frontend skills",
            avatarColor = 0xFF7C4DFF.toInt()
        ),
        User(
            id = 3, name = "Priya Sharma", email = "priya@mit.edu", password = "pass",
            college = "MIT", year = "Senior",
            bio = "ML/AI researcher turned hacker. Published 2 papers on NLP. Ready to turn research into products 🚀",
            skills = "Python,TensorFlow,PyTorch,NLP,Data Science",
            github = "github.com/priyasharma", linkedin = "linkedin.com/in/priya",
            lookingFor = "Frontend devs who can make my models look beautiful",
            avatarColor = 0xFFE040FB.toInt()
        ),
        User(
            id = 4, name = "Rohan Patel", email = "rohan@mit.edu", password = "pass",
            college = "MIT", year = "Sophomore",
            bio = "Android nerd 🤖 Kotlin is my love language. Building apps since freshman year. Let's ship something cool!",
            skills = "Kotlin,Jetpack Compose,Android,Firebase,Room",
            github = "github.com/rohanpatel", linkedin = "linkedin.com/in/rohan",
            lookingFor = "iOS developer and a backend person for a cross-platform hackathon project",
            avatarColor = 0xFF00E5FF.toInt()
        ),
        User(
            id = 5, name = "Maya Johnson", email = "maya@mit.edu", password = "pass",
            college = "MIT", year = "Junior",
            bio = "UX designer who codes. I believe great products start with empathy. Passionate about accessible design ♿",
            skills = "UI/UX,Figma,Swift,CSS,User Research",
            github = "github.com/mayaj", linkedin = "linkedin.com/in/mayaj",
            lookingFor = "Strong engineers who value design as much as code",
            avatarColor = 0xFFFF6D00.toInt()
        ),
        User(
            id = 6, name = "Arjun Reddy", email = "arjun@mit.edu", password = "pass",
            college = "MIT", year = "Senior",
            bio = "DevOps & cloud enthusiast ☁️ I'll handle your CI/CD, infra, and deployment so you can focus on features.",
            skills = "AWS,Docker,Kubernetes,Go,Terraform",
            github = "github.com/arjunreddy", linkedin = "linkedin.com/in/arjun",
            lookingFor = "Product thinkers and frontend devs — I'll handle the backend infrastructure",
            avatarColor = 0xFF00C853.toInt()
        ),
        User(
            id = 7, name = "Sneha Iyer", email = "sneha@mit.edu", password = "pass",
            college = "MIT", year = "Junior",
            bio = "Web3 builder and smart contract developer. Fascinated by DeFi and NFT tooling. ETHGlobal finalist 🏅",
            skills = "Solidity,Rust,Web3.js,React,Ethereum",
            github = "github.com/snehaiyer", linkedin = "linkedin.com/in/sneha",
            lookingFor = "Frontend devs and designers who want to build the next big DeFi app",
            avatarColor = 0xFFFFD600.toInt()
        ),
        User(
            id = 8, name = "Kiran Nair", email = "kiran@mit.edu", password = "pass",
            college = "MIT", year = "Freshman",
            bio = "Eager freshman ready to learn! Competitive programmer with 1500+ Codeforces rating. First hackathon incoming 🎉",
            skills = "C++,Python,Java,Algorithms,Data Structures",
            github = "github.com/kirannair", linkedin = "linkedin.com/in/kiran",
            lookingFor = "Patient teammates who can teach me real-world dev while I bring the algorithmic muscle",
            avatarColor = 0xFFFF1744.toInt()
        ),
        User(
            id = 9, name = "Diya Gupta", email = "diya@mit.edu", password = "pass",
            college = "MIT", year = "Sophomore",
            bio = "iOS developer & SwiftUI enthusiast 🍎 Also dabble in Flutter. Love building beautiful, fluid mobile apps.",
            skills = "Swift,SwiftUI,Flutter,Dart,Firebase",
            github = "github.com/diyagupta", linkedin = "linkedin.com/in/diya",
            lookingFor = "Android dev for a cross-platform project and someone who can do backend APIs",
            avatarColor = 0xFF448AFF.toInt()
        ),
        User(
            id = 10, name = "Vikram Singh", email = "vikram@mit.edu", password = "pass",
            college = "MIT", year = "Senior",
            bio = "Game dev & graphics programmer 🎮 Unity, Unreal, and custom engines. Let's build something immersive!",
            skills = "Unity,C#,Unreal,C++,Blender,Shader Programming",
            github = "github.com/vikramsingh", linkedin = "linkedin.com/in/vikram",
            lookingFor = "Artists, sound designers, and anyone who's passionate about interactive experiences",
            avatarColor = 0xFF651FFF.toInt()
        ),
        User(
            id = 11, name = "Ananya Krishnan", email = "ananya@mit.edu", password = "pass",
            college = "MIT", year = "Junior",
            bio = "Data engineer & viz nerd 📊 I turn messy data into stunning dashboards. D3.js is my superpower.",
            skills = "Python,SQL,D3.js,Tableau,Apache Spark",
            github = "github.com/ananyak", linkedin = "linkedin.com/in/ananya",
            lookingFor = "ML engineers and storytellers — let's build data products that people actually understand",
            avatarColor = 0xFF00BFA5.toInt()
        ),
        User(
            id = 12, name = "Rahul Verma", email = "rahul@mit.edu", password = "pass",
            college = "MIT", year = "Sophomore",
            bio = "Cybersecurity geek 🔒 CTF player and bug bounty hunter. Want to build security-focused tools at hackathons.",
            skills = "Python,Network Security,Cryptography,Linux,Penetration Testing",
            github = "github.com/rahulverma", linkedin = "linkedin.com/in/rahul",
            lookingFor = "Web devs who care about security and want to build privacy-first applications",
            avatarColor = 0xFFD50000.toInt()
        )
    )

    val hackathons = listOf(
        Hackathon(
            id = 1, name = "HackMIT",
            tagline = "Build something amazing in 36 hours",
            description = "MIT's premier hackathon bringing together 1,000+ hackers from around the world. Build hardware, software, or anything in between. Mentors from top tech companies on-site.",
            date = "Oct 15-17, 2026", venue = "MIT Stata Center, Cambridge, MA",
            teamSize = 4, prizes = "\$10,000 Grand Prize",
            organizer = "MIT", tags = "AI,Web,Mobile,Hardware",
            isOnline = false, registrationDeadline = "Oct 1, 2026",
            accentColor = 0xFF7C4DFF
        ),
        Hackathon(
            id = 2, name = "TreeHacks",
            tagline = "Hack for the future of healthcare, sustainability & education",
            description = "Stanford's flagship hackathon focused on social impact. Work on tracks like Healthcare, Sustainability, and Education. Get access to exclusive APIs and datasets.",
            date = "Nov 5-7, 2026", venue = "Stanford University, Palo Alto, CA",
            teamSize = 4, prizes = "\$5,000 per track",
            organizer = "Stanford", tags = "Health,Sustainability,EdTech,Social Good",
            isOnline = false, registrationDeadline = "Oct 20, 2026",
            accentColor = 0xFF00C853
        ),
        Hackathon(
            id = 3, name = "CalHacks",
            tagline = "The world's largest collegiate hackathon",
            description = "UC Berkeley's legendary hackathon. 2,000+ participants, 36 hours, unlimited Red Bull. Featuring sponsor prizes from Google, Meta, and Amazon.",
            date = "Nov 19-21, 2026", venue = "UC Berkeley, Berkeley, CA",
            teamSize = 4, prizes = "\$15,000 Grand Prize",
            organizer = "UC Berkeley", tags = "AI,Fintech,Web3,Open Innovation",
            isOnline = false, registrationDeadline = "Nov 5, 2026",
            accentColor = 0xFF2979FF
        ),
        Hackathon(
            id = 4, name = "ETHGlobal Online",
            tagline = "Build the decentralized future",
            description = "The biggest Web3 hackathon — fully online. Build dApps, DeFi protocols, NFT tools, and more. \$100k+ in bounties from ecosystem sponsors.",
            date = "Dec 1-14, 2026", venue = "Online (Virtual)",
            teamSize = 5, prizes = "\$100,000+ in bounties",
            organizer = "ETHGlobal", tags = "Web3,DeFi,NFT,Blockchain,Ethereum",
            isOnline = true, registrationDeadline = "Nov 25, 2026",
            accentColor = 0xFF651FFF
        ),
        Hackathon(
            id = 5, name = "Google AI Hackathon",
            tagline = "Push the boundaries of AI",
            description = "Google-sponsored AI hackathon. Get free access to Gemini APIs, TPU credits, and mentorship from Google AI researchers. Focus on responsible AI applications.",
            date = "Jan 8-10, 2027", venue = "Googleplex, Mountain View, CA",
            teamSize = 3, prizes = "\$25,000 + Google internship interviews",
            organizer = "Google", tags = "AI,ML,GenAI,Responsible AI",
            isOnline = false, registrationDeadline = "Dec 15, 2026",
            accentColor = 0xFFFF6D00
        ),
        Hackathon(
            id = 6, name = "PennApps",
            tagline = "America's first student-run hackathon, reinvented",
            description = "UPenn's iconic hackathon returns with fresh tracks. Health, Finance, Civic Tech, and an open innovation track. Industry mentors and networking opportunities.",
            date = "Sep 10-12, 2026", venue = "University of Pennsylvania, Philadelphia",
            teamSize = 4, prizes = "\$8,000 Grand Prize",
            organizer = "UPenn", tags = "Health,Finance,Civic Tech,Open",
            isOnline = false, registrationDeadline = "Aug 30, 2026",
            accentColor = 0xFFE040FB
        )
    )
}
