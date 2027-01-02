// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { serverClient } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";
import { cookies } from "next/headers";
import ms from "ms";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const GET = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    let data = {};

    if (token) {
      const route = apiRoutes.auth.me;

      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await serverClient.get(route, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }

    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
