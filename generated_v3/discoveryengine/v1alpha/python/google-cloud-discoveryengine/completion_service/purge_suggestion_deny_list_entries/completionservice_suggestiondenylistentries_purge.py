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

# [START discoveryengine_v1alpha_completionservice_purge_suggestion_deny_list_entries]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha


def purge_suggestion_deny_list_entries(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Purges suggestion deny list entries from a data store.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'global').
        collection_id: The ID of the collection (for example,
          'default_collection').
        data_store_id: The ID of the data store (for example,
          'example-data-store-id').
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1alpha.CompletionServiceClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1alpha.PurgeSuggestionDenyListEntriesRequest(
        parent=parent,
    )

    try:
        operation = client.purge_suggestion_deny_list_entries(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Purged {response.purge_count} suggestion deny list entries.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to purge suggestion deny list entries for "
            f"project_id={project_id}, location_id={location_id}, "
            f"collection_id={collection_id}, data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_completionservice_purge_suggestion_deny_list_entries]