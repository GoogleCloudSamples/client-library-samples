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

# [START documentai_v1beta3_documentservice_dataset_update]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1beta3
from google.protobuf import field_mask_pb2


def update_dataset(project_id: str, location_id: str, processor_id: str) -> None:
    """Updates a Document AI processor dataset configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the Document AI processor.
        processor_id: The ID of the processor whose dataset is being updated.
    """
    client_options = ClientOptions(
        api_endpoint=f"{location_id}-documentai.googleapis.com"
    )
    client = documentai_v1beta3.DocumentServiceClient(client_options=client_options)

    dataset = documentai_v1beta3.Dataset(
        name=f"projects/{project_id}/locations/{location_id}/processors/{processor_id}/dataset",
        unmanaged_dataset_config=documentai_v1beta3.Dataset.UnmanagedDatasetConfig(),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["unmanaged_dataset_config"])

    try:
        operation = client.update_dataset(dataset=dataset, update_mask=update_mask)
        try:
            response = operation.result()
            dataset_name = response.name if response and response.name else dataset.name
        except google.api_core.exceptions.GoogleAPICallError as e:
            # Document AI long-running operations can complete without a response payload
            if "neither response nor error set" not in str(e):
                raise
            dataset_name = dataset.name
        print(f"Dataset updated: {dataset_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the processor and dataset exist and that the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateDataset request failed for processor {processor_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentservice_dataset_update]