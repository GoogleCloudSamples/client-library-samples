# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START retail_v2beta_searchservice_search]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.SearchServiceClient()


def search(project_id: str, visitor_id: str, location_id: str) -> None:
    """Use the search method

    Args:
        project_id: The Google Cloud project ID.
        visitor_id: A unique identifier for tracking visitors, such as a browser
          cookie or session UUID. Must not change when a visitor logs in or out.
        location_id: The Google Cloud location ID (use 'global' for Cloud Retail
          Search).
    """
    placement = (
        f"projects/{project_id}/locations/{location_id}/catalogs/default_catalog/"
        f"servingConfigs/default_serving_config"
    )

    request = retail_v2beta.SearchRequest(
        placement=placement,
        visitor_id=visitor_id,
        query="shoes",
        page_size=10,
    )

    try:
        response = client.search(request=request)
        print("Search results:")
        for result in response:
            print(f"Product ID: {result.id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: Search request failed for serving config default_serving_config "
            f"in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_searchservice_search]