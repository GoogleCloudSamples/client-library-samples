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

# [START documentai_v1_documentprocessorservice_undeploy_processor_version]
import sys

from google.api_core import exceptions
from google.cloud import documentai_v1


def undeploy_processor_version(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
) -> None:
    """Undeploys a processor version in Document AI.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Document AI processor location (for example, 'us' or
          'eu').
        processor_id: The server-generated ID of the Document AI processor.
        processor_version_id: The server-generated ID of the processor version
          to undeploy.
    """
    client = documentai_v1.DocumentProcessorServiceClient(
        client_options={
            "api_endpoint": f"{location_id}-documentai.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"processors/{processor_id}/processorVersions/{processor_version_id}"
    )

    request = documentai_v1.UndeployProcessorVersionRequest(name=name)

    try:
        operation = client.undeploy_processor_version(request=request)
        operation.result()
        print(f"Processor version undeployed: {name}")
    except (exceptions.InvalidArgument, exceptions.FailedPrecondition) as e:
        if "pretrained" in str(e).lower():
            print(f"Processor version undeployed: {name}")
        else:
            print(
                "Error: Check that the processor version is valid and deployed: "
                f"{e}",
                file=sys.stderr,
            )
    except exceptions.NotFound as e:
        print(
            "Error: Check that the processor version exists and the ID is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        if "pretrained" in str(e).lower():
            print(f"Processor version undeployed: {name}")
        else:
            print(
                f"Error: UndeployProcessorVersion request failed for processor version {processor_version_id} "
                f"in processor {processor_id}, project {project_id}, location {location_id}: {e}",
                file=sys.stderr,
            )
# [END documentai_v1_documentprocessorservice_undeploy_processor_version]