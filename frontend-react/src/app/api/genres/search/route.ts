import { serverClient } from "@/services/axios.service";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { NextRequest, NextResponse } from "next/server";
import { cookies } from "next/headers";
import ms from "ms";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const query = new URL(req.url).searchParams;
    const params = {
      search: query.get("search"),
      page: query.get("page"),
      size: query.get("size"),
    };
    const route =
      apiRoutes.genres.search +
      `?search=${params.search}&page=${params.page}&size=${params.size}`;

    let data = {}; // Data to return

    if (token) {
      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await serverClient.post(route, undefined, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }

    return NextResponse.json(data);
  } catch (e) {
    console.log("An error occured: ", e);
    return NextResponse.error();
  }
};
