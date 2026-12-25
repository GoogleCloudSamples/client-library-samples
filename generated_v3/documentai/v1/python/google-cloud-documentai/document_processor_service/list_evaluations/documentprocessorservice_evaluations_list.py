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

# [START documentai_v1_documentprocessorservice_evaluations_list]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1


def list_evaluations(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
) -> None:
    """Lists evaluations for a Document AI processor version.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region or multi-region) where the processor resides (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor, read from an existing Processor resource.
        processor_version_id: The identifier of the processor version (for example, a custom trained version ID or pretrained version tag), read from an existing ProcessorVersion resource.
    """
    # Location-specific endpoint configuration for Document AI access
    client_options = {"api_endpoint": f"{location_id}-documentai.googleapis.com"}
    processor_client = documentai_v1.DocumentProcessorServiceClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
        f"/processorVersions/{processor_version_id}"
    )

    request = documentai_v1.ListEvaluationsRequest(
        parent=parent,
        page_size=10,
    )

    try:
        response = processor_client.list_evaluations(request=request)
        count = 0
        for evaluation in response:
            count += 1
            print(f"Evaluation resource name: {evaluation.name}")
            print(f"Create time: {evaluation.create_time}")
        print(
            f"Listed {count} evaluations for processor version "
            f"{processor_version_id}."
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to list evaluations for project={project_id} "
            f"location={location_id} processor={processor_id} "
            f"processor_version={processor_version_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1_documentprocessorservice_evaluations_list]