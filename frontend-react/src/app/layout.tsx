import type { Metadata } from "next";
import "./globals.css"; 

export const metadata: Metadata = {
  title: "Admin4Stream",
  description: "Admin4Stream",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="fr" data-theme="mytheme">
      <body>{children}</body>
    </html>
  );
}
