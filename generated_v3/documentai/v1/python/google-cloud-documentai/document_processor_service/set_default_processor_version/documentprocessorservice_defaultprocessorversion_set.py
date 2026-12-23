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

# [START documentai_v1_documentprocessorservice_set_default_processor_version]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1


def set_default_processor_version(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
) -> None:
    """Set the default processor version for a Document AI processor.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the processor is hosted (for
          example, 'us' or 'eu').
        processor_id: The ID of the processor.
        processor_version_id: The ID of the processor version to set as default.
    """
    client_options = ClientOptions(
        api_endpoint=f"{location_id}-documentai.googleapis.com"
    )
    client = documentai_v1.DocumentProcessorServiceClient(
        client_options=client_options
    )

    processor = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
    )
    default_processor_version = (
        f"projects/{project_id}/locations/{location_id}/processors/"
        f"{processor_id}/processorVersions/{processor_version_id}"
    )

    request = documentai_v1.SetDefaultProcessorVersionRequest(
        processor=processor,
        default_processor_version=default_processor_version,
    )

    try:
        operation = client.set_default_processor_version(request=request)
        operation.result()
        print(f"Default processor version set: {default_processor_version}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to set default processor version for "
            f"project_id={project_id} location_id={location_id} "
            f"processor_id={processor_id} "
            f"processor_version_id={processor_version_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END documentai_v1_documentprocessorservice_set_default_processor_version]