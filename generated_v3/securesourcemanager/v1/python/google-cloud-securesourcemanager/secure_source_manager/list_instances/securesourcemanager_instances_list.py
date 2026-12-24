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

# [START securesourcemanager_v1_securesourcemanager_instances_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def list_instances(project_id: str, location_id: str) -> None:
    """List Secure Source Manager instances in a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the instances.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    request = securesourcemanager_v1.ListInstancesRequest(
        parent=parent,
    )

    try:
        response = client.list_instances(request=request)
        for instance in response:
            print(f"Instance name: {instance.name}")
            print(f"State: {instance.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list Secure Source Manager instances in project {project_id!r}, location {location_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_instances_list]