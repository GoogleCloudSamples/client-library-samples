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

# [START discoveryengine_v1alpha_completionservice_complete_query]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.CompletionServiceClient()


def complete_query(project_id: str, location_id: str, data_store_id: str) -> None:
    """Completes query suggestions for a given search prefix.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The geographic location of the data store, such as 'global'.
        data_store_id: The unique identifier of the DataStore (for example, 'default_data_store').
    """
    data_store = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )
    query = "goog"

    request = discoveryengine_v1alpha.CompleteQueryRequest(
        data_store=data_store,
        query=query,
    )

    try:
        response = client.complete_query(request=request)
        print(f"Query suggestions count: {len(response.query_suggestions)}")
        for suggestion in response.query_suggestions:
            print(f"Suggestion: {suggestion.suggestion}")
        print(f"Tail match triggered: {response.tail_match_triggered}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: complete_query failed for project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_completionservice_complete_query]