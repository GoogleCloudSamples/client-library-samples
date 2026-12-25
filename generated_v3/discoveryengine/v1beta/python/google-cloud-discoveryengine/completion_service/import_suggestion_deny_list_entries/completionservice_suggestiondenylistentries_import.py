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

# [START discoveryengine_v1beta_completionservice_import_suggestion_deny_list_entries]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def import_suggestion_deny_list_entries(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
) -> None:
    """Import suggestion deny list entries into a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        collection_id: ID of the Collection (for example, 'default_collection').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1beta.CompletionServiceClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/dataStores/{data_store_id}"
    )

    inline_source = (
        discoveryengine_v1beta.ImportSuggestionDenyListEntriesRequest.InlineSource(
            entries=[
                discoveryengine_v1beta.SuggestionDenyListEntry(
                    block_phrase="example-deny-phrase",
                    match_operator=discoveryengine_v1beta.SuggestionDenyListEntry.MatchOperator.EXACT_MATCH,
                )
            ]
        )
    )

    request = discoveryengine_v1beta.ImportSuggestionDenyListEntriesRequest(
        parent=parent,
        inline_source=inline_source,
    )

    try:
        operation = client.import_suggestion_deny_list_entries(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(response)
        print(f"Imported entries count: {response.imported_entries_count}")
    except google.api_core.exceptions.GoogleAPICallError as exception:
        print(
            f"error: failed to import suggestion deny list entries for project_id={project_id}, location_id={location_id}, collection_id={collection_id}, data_store_id={data_store_id}: {exception}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_completionservice_import_suggestion_deny_list_entries]