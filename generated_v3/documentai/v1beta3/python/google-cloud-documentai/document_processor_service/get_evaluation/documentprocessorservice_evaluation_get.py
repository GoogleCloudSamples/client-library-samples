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

# [START documentai_v1beta3_documentprocessorservice_evaluation_get]
import sys

from google.api_core import exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import documentai_v1beta3

client = documentai_v1beta3.DocumentProcessorServiceClient()


def get_evaluation(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
    evaluation_id: str,
) -> None:
    """Use the get_evaluation method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the processor (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor.
        processor_version_id: The server-generated ID of the processor version.
        evaluation_id: The server-generated ID of the evaluation.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/processors/"
        f"{processor_id}/processorVersions/{processor_version_id}/evaluations/"
        f"{evaluation_id}"
    )

    client_options = ClientOptions(
        api_endpoint=f"{location_id}-documentai.googleapis.com"
    )
    evaluation_client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options=client_options
    )

    request = documentai_v1beta3.GetEvaluationRequest(
        name=name,
    )

    try:
        response = evaluation_client.get_evaluation(request=request)
        print(f"Evaluation name: {response.name}")
        print(f"Evaluation create time: {response.create_time}")
    except exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetEvaluation request failed for evaluation {evaluation_id} "
            f"under processor version {processor_version_id} in processor {processor_id}, "
            f"location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentprocessorservice_evaluation_get]