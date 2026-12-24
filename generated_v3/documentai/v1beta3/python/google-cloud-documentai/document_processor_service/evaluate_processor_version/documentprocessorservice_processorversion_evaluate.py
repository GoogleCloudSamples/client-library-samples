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

# [START documentai_v1beta3_documentprocessorservice_evaluate_processor_version]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def evaluate_processor_version(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
) -> None:
    """Evaluates a processor version against a dataset.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the processor version is located (for example, 'us' or 'eu').
        processor_id: Server-generated ID of the processor (for example, '2a3b4c5d6e7f8a9b'). Read this from an existing processor.
        processor_version_id: Server-generated ID of the processor version (for example, 'pretrained-ocr-v1.0-2020-09-23'). Read this from an existing processor version.
    """
    client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options=ClientOptions(
            api_endpoint=f"{location_id}-documentai.googleapis.com"
        )
    )

    processor_version = (
        f"projects/{project_id}/locations/{location_id}/processors/"
        f"{processor_id}/processorVersions/{processor_version_id}"
    )

    request = documentai_v1beta3.EvaluateProcessorVersionRequest(
        processor_version=processor_version,
    )

    try:
        # EvaluateProcessorVersion is a long-running operation; wait for it to complete.
        operation = client.evaluate_processor_version(request=request)
        response = operation.result()

        print(f"Evaluation resource name: {response.evaluation}")
    except (
        google.api_core.exceptions.FailedPrecondition,
        google.api_core.exceptions.GoogleAPICallError,
    ) as err:
        print(
            f"error: failed to evaluate processor version '{processor_version_id}' "
            f"for processor '{processor_id}' in project '{project_id}' "
            f"location '{location_id}': {err}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1beta3_documentprocessorservice_evaluate_processor_version]