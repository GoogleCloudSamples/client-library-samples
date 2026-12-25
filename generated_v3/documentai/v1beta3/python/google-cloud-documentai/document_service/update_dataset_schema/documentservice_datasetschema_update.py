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

# [START documentai_v1beta3_documentservice_datasetschema_update]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1beta3
from google.protobuf import field_mask_pb2

client = documentai_v1beta3.DocumentServiceClient()


def update_dataset_schema(
    project_id: str, location_id: str, processor_id: str
) -> None:
    """Updates the dataset schema for a Document AI processor.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the processor (for
          example, 'us' or 'eu').
        processor_id: The ID of the processor whose dataset schema is being
          updated.
    """
    # Initialize the regional Document AI client.
    client = documentai_v1beta3.DocumentServiceClient(
        client_options=ClientOptions(
            api_endpoint=f"{location_id}-documentai.googleapis.com"
        )
    )

    schema_name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}/dataset/datasetSchema"
    dataset_schema = documentai_v1beta3.DatasetSchema(
        name=schema_name,
        document_schema=documentai_v1beta3.DocumentSchema(
            description="Updated schema definition for dataset entities",
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["document_schema"])

    try:
        response = client.update_dataset_schema(
            dataset_schema=dataset_schema,
            update_mask=update_mask,
        )
        print(f"Updated dataset schema: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the processor and dataset exist and the IDs are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateDatasetSchema request failed for processor {processor_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentservice_datasetschema_update]