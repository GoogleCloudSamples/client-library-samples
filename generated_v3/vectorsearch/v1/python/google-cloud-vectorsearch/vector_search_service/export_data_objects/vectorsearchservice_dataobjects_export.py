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

# [START vectorsearch_v1_vectorsearchservice_export_data_objects]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1


def export_data_objects(
    project_id: str,
    location_id: str,
    collection_id: str,
    export_uri: str,
) -> None:
    """Exports data objects from a collection to Cloud Storage.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: The ID of the Collection (for example, 'example-collection-id').
        export_uri: Cloud Storage URI prefix where data objects are exported (for example, 'gs://example-bucket/export/'). The bucket must reside in the same region as the collection.
    """
    client = vectorsearch_v1.VectorSearchServiceClient()

    name = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    gcs_destination = (
        vectorsearch_v1.ExportDataObjectsRequest.GcsExportDestination(
            export_uri=export_uri,
            format=vectorsearch_v1.ExportDataObjectsRequest.GcsExportDestination.Format.JSONL,
        )
    )

    request = vectorsearch_v1.ExportDataObjectsRequest(
        name=name,
        gcs_destination=gcs_destination,
    )

    try:
        operation = client.export_data_objects(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        response = operation.result()
        print(f"Export completed successfully: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to export data objects for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}, "
            f"export_uri={export_uri}: {e}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_vectorsearchservice_export_data_objects]