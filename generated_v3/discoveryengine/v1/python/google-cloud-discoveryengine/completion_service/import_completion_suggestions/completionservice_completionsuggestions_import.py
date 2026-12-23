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

# [START discoveryengine_v1_completionservice_import_completion_suggestions]
import sys

from google.api_core import exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import discoveryengine_v1


def import_completion_suggestions(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
    dataset_id: str,
    table_id: str,
) -> None:
    """Imports completion suggestions into a data store from BigQuery.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region or 'global' (for example,
          'global').
        collection_id: The ID of the Collection (for example,
          'default_collection').
        data_store_id: The ID of the DataStore (for example,
          'example-datastore-id').
        dataset_id: The BigQuery dataset ID containing the suggestions table
          (for example, 'example_dataset').
        table_id: The BigQuery table ID containing the suggestions (for
          example, 'suggestions').
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1.CompletionServiceClient(client_options=client_options)

    # Construct the parent resource name including the collection ID as required by ImportCompletionSuggestions.
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/dataStores/{data_store_id}"
    )

    bigquery_source = discoveryengine_v1.BigQuerySource(
        project_id=project_id,
        dataset_id=dataset_id,
        table_id=table_id,
    )

    request = discoveryengine_v1.ImportCompletionSuggestionsRequest(
        parent=parent,
        bigquery_source=bigquery_source,
    )

    try:
        operation = client.import_completion_suggestions(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Import completed successfully: {response}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to import completion suggestions for project={project_id}, "
            f"location={location_id}, collection={collection_id}, data_store={data_store_id}, "
            f"dataset_id={dataset_id}, table_id={table_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_completionservice_import_completion_suggestions]