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

# [START discoveryengine_v1_completionservice_complete_query]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.CompletionServiceClient()


def complete_query(project_id: str, location_id: str, data_store_id: str) -> None:
    """Use the complete_query method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The unique identifier of the DataStore.
    """
    data_store = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    query = "goog"

    request = discoveryengine_v1.CompleteQueryRequest(
        data_store=data_store,
        query=query,
    )

    try:
        response = client.complete_query(request=request)
        print(f"Completed query for prefix: {query}")
        for suggestion in response.query_suggestions:
            print(f"Suggestion: {suggestion.suggestion}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to complete query for project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_completionservice_complete_query]