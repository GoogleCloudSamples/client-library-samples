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

# [START documentai_v1beta3_documentprocessorservice_enable_processor]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1beta3

client = documentai_v1beta3.DocumentProcessorServiceClient()


def enable_processor(project_id: str, location_id: str, processor_id: str) -> None:
    """Enables a processor in Document AI.

    Args:
        project_id: The Google Cloud project ID hosting the processor.
        location_id: The Google Cloud location where the processor is located.
        processor_id: The server-generated ID of the processor to enable.
    """
    name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"

    request = documentai_v1beta3.EnableProcessorRequest(
        name=name,
    )

    try:
        operation = client.enable_processor(request=request)
        operation.result()
        print(f"Processor enabled: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Check that the processor is disabled before attempting to enable it: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: EnableProcessor request failed for processor {processor_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentprocessorservice_enable_processor]