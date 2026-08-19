package com.example.hackmatch.data.seed

import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.data.model.User

object SeedData {

    val users = listOf(
        User(
            id = 2, name = "Aarav Mehta", email = "aarav@mit.edu", password = "pass",
            college = "MIT", year = "3rd",
            bio = "Full-stack dev obsessed with building slick UIs. Love React + Node. Won 3 hackathons last year 🏆",
            skills = "React,Node.js,TypeScript,Figma,MongoDB",
            github = "github.com/aaravmehta", linkedin = "linkedin.com/in/aarav",
            lookingFor = "Backend wizard and a designer to complement my frontend skills",
            avatarColor = 0xFF7C4DFF.toInt()
        ),
        User(
            id = 3, name = "Priya Sharma", email = "priya@mit.edu", password = "pass",
            college = "MIT", year = "4th",
            bio = "ML/AI researcher turned hacker. Published 2 papers on NLP. Ready to turn research into products 🚀",
            skills = "Python,TensorFlow,PyTorch,NLP,Data Science",
            github = "github.com/priyasharma", linkedin = "linkedin.com/in/priya",
            lookingFor = "Frontend devs who can make my models look beautiful",
            avatarColor = 0xFFE040FB.toInt()
        ),
        User(
            id = 4, name = "Rohan Patel", email = "rohan@mit.edu", password = "pass",
            college = "MIT", year = "2nd",
            bio = "Android nerd 🤖 Kotlin is my love language. Building apps since freshman year. Let's ship something cool!",
            skills = "Kotlin,Jetpack Compose,Android,Firebase,Room",
            github = "github.com/rohanpatel", linkedin = "linkedin.com/in/rohan",
            lookingFor = "iOS developer and a backend person for a cross-platform hackathon project",
            avatarColor = 0xFF00E5FF.toInt()
        )
    )

    val hackathons = listOf(
        Hackathon(
            id = 1, name = "Lam Research Challenge 2026",
            tagline = "Innovate for the future of semiconductor technology",
            description = "National level challenge for engineering students to solve complex industry problems.",
            date = "Aug 2026", venue = "IIT Bombay / T-Works",
            teamSize = 4, prizes = "₹40,00,000",
            organizer = "Lam Research, IIT Bombay", tags = "Semiconductors,Hardware,Innovation",
            registrationDeadline = "26-08-26",
            registrationUrl = "https://lrc2026.tworks.in/team-register?utm_source=iitb",
            accentColor = 0xFFF04A5E
        ),
        Hackathon(
            id = 2, name = "EPICS in IEEE - Oct 2026",
            tagline = "Engineering Projects in Community Service",
            description = "Implement engineering solutions to solve community problems in collaboration with NGOs.",
            date = "Oct 1, 2026", venue = "Global (Virtual)",
            teamSize = 5, prizes = "$10,000",
            organizer = "IEEE", tags = "Social Good,Community,Engineering",
            registrationDeadline = "01-10-26",
            registrationUrl = "https://epics.ieee.org/october-2026-epics-in-ieee-call-for-proposals/",
            accentColor = 0xFF00D1FF
        ),
        Hackathon(
            id = 3, name = "OpenCV AI Competition 2026",
            tagline = "The world's largest spatial AI competition",
            description = "Create innovative spatial AI applications using OpenCV and AWS infrastructure.",
            date = "Oct 27, 2026", venue = "Online",
            teamSize = 4, prizes = "$12,000",
            organizer = "OpenCV, AWS", tags = "Computer Vision,AI,AWS",
            registrationDeadline = "27-10-26",
            registrationUrl = "https://opencv26.devpost.com/",
            accentColor = 0xFF4ADE80
        ),
        Hackathon(
            id = 4, name = "RakshaTech Synapse",
            tagline = "Defense Technology & Start-up Challenge",
            description = "Incubate your defense-tech startup with funding and mentorship from IHFC.",
            date = "Aug 26, 2026", venue = "IIT Delhi",
            teamSize = 3, prizes = "Funding Up to ₹5 crores",
            organizer = "IHFC (IIT Delhi)", tags = "Defense,Startup,Robotics",
            registrationDeadline = "26-08-26",
            registrationUrl = "https://ihfc.accubate.app/ext/form/23801/1/apply",
            accentColor = 0xFFF59E0B
        ),
        Hackathon(
            id = 5, name = "Digital Shram Sankalp",
            tagline = "Reimagining India's Labour Ecosystem with AI",
            description = "Build AI solutions to improve labor welfare and ecosystem efficiency in India.",
            date = "Sep 5, 2026", venue = "New Delhi / Hybrid",
            teamSize = 4, prizes = "₹1,40,000",
            organizer = "Ministry of Labour & Employment", tags = "AI,Governance,Labour",
            registrationDeadline = "05-09-26",
            registrationUrl = "https://innovateindia.mygov.in/digital-shram-sankalp/",
            accentColor = 0xFF8B5CF6
        ),
        Hackathon(
            id = 6, name = "TVS Credit E.P.I.C 8.0 - IT Challenge",
            tagline = "Experience, Participate, Innovate, Conquer",
            description = "Showcase your IT skills and get a chance to bag PPIs and cash rewards.",
            date = "Aug 14, 2026", venue = "Online / TVS Credit HQ",
            teamSize = 3, prizes = "₹ 2,50,000 + PPI",
            organizer = "TVS Credit", tags = "IT,Coding,PPI",
            registrationDeadline = "14-08-26",
            registrationUrl = "https://unstop.com/competitions/crp-tvs-credit-epic-80-it-challenge-epic-season-8-tvs-credit-1701115",
            accentColor = 0xFFEC4899
        ),
        Hackathon(
            id = 7, name = "TECHNOVA National AI Innovation Challenge",
            tagline = "Shaping the Future with AI",
            description = "A platform for students to present AI-driven solutions to real-world problems.",
            date = "Aug 25, 2026", venue = "TSM Campus",
            teamSize = 4, prizes = "₹10,00,000",
            organizer = "TSM", tags = "AI,Innovation,National",
            registrationDeadline = "25-08-26",
            registrationUrl = "https://tsm.ac.in/technova2026/",
            accentColor = 0xFF10B981
        ),
        Hackathon(
            id = 8, name = "The Great Agent Hackathon",
            tagline = "Building the Next Generation of AI Agents",
            description = "Focus on building autonomous agents that can solve complex tasks.",
            date = "Sep 2026", venue = "Online",
            teamSize = 3, prizes = "$15,000",
            organizer = "Devpost", tags = "AI,Agents,Automation",
            registrationDeadline = "Sep 15, 2026",
            registrationUrl = "https://the-great-agent-hackathon.devpost.com/",
            accentColor = 0xFF3B82F6
        ),
        Hackathon(
            id = 9, name = "GE Healthcare Precision Care Challenge",
            tagline = "Innovating for Better Patient Outcomes",
            description = "Solve challenges in healthcare precision using technology and data.",
            date = "Oct 2026", venue = "Bangalore",
            teamSize = 4, prizes = "₹5,00,000 + Internship",
            organizer = "GE Healthcare", tags = "HealthTech,AI,PrecisionCare",
            registrationDeadline = "Oct 10, 2026",
            registrationUrl = "https://unstop.com/hackathons/crp-precision-care-challenge-2026-ge-healthcare-1731208",
            accentColor = 0xFF6366F1
        )
    )
}
