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

# [START ces_v1_agentservice_import_app]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def import_app(project_id: str, location_id: str, gcs_uri: str) -> None:
    """Imports an app archive into Customer Engagement Suite.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud region or location.
        gcs_uri: Cloud Storage URI from which to import the app archive.
    """
    client = ces_v1.AgentServiceClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}"

    request = ces_v1.ImportAppRequest(
        parent=parent,
        gcs_uri=gcs_uri,
    )

    try:
        # ImportApp initiates a long-running operation.
        operation = client.import_app(request=request)
        response = operation.result()
        print(f"Imported app: {response.name}")
        if response.warnings:
            print(f"Warnings: {response.warnings}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import app in project={project_id} "
            f"location={location_id} gcs_uri={gcs_uri}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_import_app]