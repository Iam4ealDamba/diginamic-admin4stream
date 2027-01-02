// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { NextRequest, NextResponse } from "next/server";
import { apiRoutes } from "@/models/routes/routes.model";
import { serverClient } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import axios from "axios";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const GET = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const route = apiRoutes.dashboard.stats;

    let data = {};

    if (token) {
      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await serverClient.get(route, {
          headers: { Authorization: `Bearer ${token}` },
        })
      );
    }

    console.log(data);

    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
