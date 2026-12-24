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

# [START documentai_v1_documentprocessorservice_evaluation_get]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1

client = documentai_v1.DocumentProcessorServiceClient()


def get_evaluation(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
    evaluation_id: str,
) -> None:
    """Retrieves evaluation details for a Document AI processor version.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region where the processor
          is located, such as 'us' or 'eu'.
        processor_id: The server-generated ID of the processor.
        processor_version_id: The server-generated ID of the processor version.
        evaluation_id: The server-generated ID of the evaluation.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
        f"/processorVersions/{processor_version_id}/evaluations/{evaluation_id}"
    )

    try:
        request = documentai_v1.GetEvaluationRequest(name=name)
        response = client.get_evaluation(request=request)

        print(f"Evaluation name: {response.name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetEvaluation request failed for evaluation {evaluation_id}"
            f" in processor version {processor_version_id}, processor {processor_id},"
            f" location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1_documentprocessorservice_evaluation_get]