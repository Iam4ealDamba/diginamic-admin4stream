import { apiRoutes } from "@/models/routes/routes.model";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { customAxios } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const PUT = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const id = req.nextUrl.searchParams.get("id");
    const route = apiRoutes.subscribers.base + "/update-password/" + id;
    const body = await req.json();

    let data = {}; // Data to return

    if (token) {
      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await customAxios.put(route, body, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }
    // const data = (await customAxios.put(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
