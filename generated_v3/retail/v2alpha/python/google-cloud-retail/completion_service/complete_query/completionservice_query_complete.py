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

# [START retail_v2alpha_completionservice_complete_query]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def complete_query(project_id: str, location_id: str, catalog_id: str) -> None:
    """Completes a query to generate autocomplete suggestions.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (typically 'global').
        catalog_id: The Retail catalog ID (typically 'default_catalog').
    """
    client = retail_v2alpha.CompletionServiceClient()

    catalog = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    query = "shoes"

    request = retail_v2alpha.CompleteQueryRequest(
        catalog=catalog,
        query=query,
    )

    try:
        response = client.complete_query(request=request)
        print(f"Completed query for: '{query}'")
        if response.completion_results:
            for result in response.completion_results:
                print(f"Suggestion: {result.suggestion}")
        else:
            print("No suggestions found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CompleteQuery request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_completionservice_complete_query]