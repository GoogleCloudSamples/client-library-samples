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

# [START networksecurity_v1_intercept_interceptdeployments_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.InterceptClient()


def list_intercept_deployments(project_id: str, location_id: str) -> None:
    """Lists Intercept deployments in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or zone (for example, 'us-central1-a').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_security_v1.ListInterceptDeploymentsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_intercept_deployments(request=request)
        for deployment in page_result:
            print(f"Deployment name: {deployment.name}")
            print(f"Deployment state: {deployment.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_intercept_deployments failed for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptdeployments_list]