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

# [START discoveryengine_v1beta_completionservice_purge_completion_suggestions]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.CompletionServiceClient()


def purge_completion_suggestions(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Purges completion suggestions for a data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located (for
          example, 'global').
        collection_id: The ID of the Collection (for example,
          'default_collection').
        data_store_id: The ID of the DataStore (for example,
          'default_data_store').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1beta.PurgeCompletionSuggestionsRequest(
        parent=parent,
    )

    try:
        operation = client.purge_completion_suggestions(request=request)
        print(f"Operation Name: {operation.operation.name}")
        print(f"Done: {operation.done()}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to purge completion suggestions for "
            f"project_id={project_id}, location_id={location_id}, "
            f"collection_id={collection_id}, data_store_id={data_store_id}: "
            f"{e.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_completionservice_purge_completion_suggestions]