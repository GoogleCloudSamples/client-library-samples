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

# [START documentai_v1beta3_documentservice_datasetschema_get]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1beta3

client = documentai_v1beta3.DocumentServiceClient()


def get_dataset_schema(project_id: str, location_id: str, processor_id: str) -> None:
    """Retrieves the dataset schema for a Document AI processor.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the processor is hosted.
        processor_id: The server-generated ID of the Document AI processor.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
        "/dataset/datasetSchema"
    )

    request = documentai_v1beta3.GetDatasetSchemaRequest(name=name)

    try:
        response = client.get_dataset_schema(request=request)
        print(f"Dataset schema name: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the processor and dataset schema exist and that"
            f" the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Failed to get dataset schema for processor {processor_id}"
            f" in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentservice_datasetschema_get]