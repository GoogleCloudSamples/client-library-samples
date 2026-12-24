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

# [START discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.CompletionServiceClient()


def import_suggestion_deny_list_entries(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Imports entries into a suggestion deny list for a data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the DataStore (for example, 'global').
        collection_id: The ID of the Collection (for example, 'default_collection').
        data_store_id: The ID of the DataStore (for example, 'default_data_store').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/dataStores/{data_store_id}"
    )

    inline_source = (
        discoveryengine_v1.ImportSuggestionDenyListEntriesRequest.InlineSource(
            entries=[
                discoveryengine_v1.SuggestionDenyListEntry(
                    block_phrase="example-deny-phrase",
                    match_operator=discoveryengine_v1.SuggestionDenyListEntry.MatchOperator.EXACT_MATCH,
                )
            ]
        )
    )

    request = discoveryengine_v1.ImportSuggestionDenyListEntriesRequest(
        parent=parent,
        inline_source=inline_source,
    )

    try:
        operation = client.import_suggestion_deny_list_entries(request=request)
        response = operation.result()

        print(f"Imported entries count: {response.imported_entries_count}")
        print(f"Rejected entries count: {response.failed_entries_count}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to import suggestion deny list entries for "
            f"project_id={project_id} location_id={location_id} "
            f"collection_id={collection_id} data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]