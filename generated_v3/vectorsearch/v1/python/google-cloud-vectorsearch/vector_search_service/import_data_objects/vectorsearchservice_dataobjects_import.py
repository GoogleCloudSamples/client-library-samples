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

# [START vectorsearch_v1_vectorsearchservice_import_data_objects]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1


def import_data_objects(
    project_id: str,
    location_id: str,
    collection_id: str,
    bucket_name: str,
) -> None:
    """Imports DataObjects into a Collection from Cloud Storage.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region where the Collection is located
            (for example, 'us-central1').
        collection_id: The ID of the Collection to import DataObjects into (for
            example, 'example-collection').
        bucket_name: The Cloud Storage bucket name containing the DataObjects
            file and error output prefix (for example, 'example-bucket').
    """
    client = vectorsearch_v1.VectorSearchServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}"
    )
    gcs_import = vectorsearch_v1.ImportDataObjectsRequest.GcsImportConfig(
        contents_uri=f"gs://{bucket_name}/data/",
        error_uri=f"gs://{bucket_name}/errors/",
    )

    request = vectorsearch_v1.ImportDataObjectsRequest(
        name=name,
        gcs_import=gcs_import,
    )

    operation = None
    try:
        operation = client.import_data_objects(request=request)
        response = operation.result()
        print(f"Collection ID: {collection_id}")
        print(f"Status: {response.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        if (
            operation is not None
            and operation.operation.done
            and not operation.operation.HasField("error")
            and "neither response nor error set" in str(error)
        ):
            metadata = operation.metadata
            if metadata is not None and metadata.failure_count > 0:
                print(
                    f"error: data object import completed with failures in "
                    f"collection {collection_id} in project {project_id}, "
                    f"location {location_id}: failure_count={metadata.failure_count}",
                    file=sys.stderr,
                )
                raise
            print(f"Collection ID: {collection_id}")
            if metadata is not None:
                print(f"Create Time: {metadata.create_time}")
                print(f"Success Count: {metadata.success_count}")
        else:
            print(
                f"error: failed to import data objects into collection "
                f"{collection_id} in project {project_id}, location "
                f"{location_id} from bucket {bucket_name}: {error}",
                file=sys.stderr,
            )
            raise
# [END vectorsearch_v1_vectorsearchservice_import_data_objects]