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

# [START containeranalysis_v1_containeranalysis_export_sbom]
import sys

import google.api_core.exceptions
from google.cloud.devtools import containeranalysis_v1

client = containeranalysis_v1.ContainerAnalysisClient()


def export_sbom(project_id: str, resource_url_id: str) -> None:
    """Use the export_sbom method

    Args:
        project_id: The Google Cloud project ID.
        resource_url_id: The identifier or URL of the target resource (such as a container image) to generate an SBOM for.
    """
    name = f"projects/{project_id}/resources/{resource_url_id}"
    cloud_storage_location = (
        containeranalysis_v1.ExportSBOMRequest.CloudStorageLocation()
    )

    request = containeranalysis_v1.ExportSBOMRequest(
        name=name,
        cloud_storage_location=cloud_storage_location,
    )

    try:
        response = client.export_sbom(request=request)
        print(f"Exported SBOM discovery occurrence: {response.discovery_occurrence}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ExportSBOM request failed for resource {resource_url_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END containeranalysis_v1_containeranalysis_export_sbom]