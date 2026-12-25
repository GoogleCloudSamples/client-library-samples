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

# [START securesourcemanager_v1_securesourcemanager_repository_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_repository(
    location_id: str, repository_id: str, instance_id: str, project_id: str
) -> None:
    """Creates a repository in a Secure Source Manager instance.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager
          instance and repository are located (for example, 'us-central1').
        repository_id: Caller-chosen ID for the repository (for example,
          'example-repo'). Must be 4-63 characters, containing only lowercase
          letters, digits, and hyphens (/[a-z][0-9]-/).
        instance_id: The ID of the existing Secure Source Manager instance where
          the repository is hosted (for example, 'example-instance').
        project_id: The Google Cloud project ID in which to create the
          repository (for example, 'example-project-id').
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    parent = f"projects/{project_id}/locations/{location_id}"
    repository = securesourcemanager_v1.Repository(
        instance=f"projects/{project_id}/locations/{location_id}/instances/{instance_id}",
        description="Sample Secure Source Manager repository",
    )

    try:
        operation = client.create_repository(
            parent=parent,
            repository=repository,
            repository_id=repository_id,
        )
        response = operation.result()
        print(f"Created repository: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create repository {repository_id} in instance {instance_id} "
            f"(project={project_id}, location={location_id}): {error.message}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_repository_create]