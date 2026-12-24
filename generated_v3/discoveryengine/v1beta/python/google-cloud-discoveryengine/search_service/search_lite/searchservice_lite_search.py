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

# [START discoveryengine_v1beta_searchservice_lite_search]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.SearchServiceClient()


def search_lite(project_id: str, engine_id: str, location_id: str, query: str) -> None:
    """Performs a public website search using the SearchLite method.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        engine_id: ID of the Engine (for example, 'example-engine-id').
        location_id: The Google Cloud location (for example, 'global').
        query: The raw search query string (for example, 'Google').
    """
    serving_config = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"default_collection/engines/{engine_id}/servingConfigs/default_serving_config"
    )

    request = discoveryengine_v1beta.SearchRequest(
        serving_config=serving_config,
        query=query,
        page_size=10,
    )

    try:
        response = client.search_lite(request=request)
        result_count = 0
        for result in response:
            result_count += 1
            print(f"Result ID: {result.id}")
            print(f"Document resource name: {result.document.name}")
        print(f"Search Lite completed for engine {engine_id} with {result_count} results.")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: search_lite failed for project_id={project_id} "
            f"location_id={location_id} engine_id={engine_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_searchservice_lite_search]