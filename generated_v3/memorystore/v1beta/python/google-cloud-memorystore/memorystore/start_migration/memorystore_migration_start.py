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

# [START memorystore_v1beta_memorystore_start_migration]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient()


def start_migration(
    project_id: str,
    location_id: str,
    instance_id: str,
    network_attachment_id: str,
) -> None:
    """Starts a migration from a self-managed source to a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        instance_id: The ID of the target Memorystore instance (for example, 'example-instance-id').
        network_attachment_id: The ID of the Private Service Connect Network Attachment (for example, 'example-network-attachment').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    self_managed_source = memorystore_v1beta.SelfManagedSource(
        ip_address="10.10.0.5",
        port=6379,
        network_attachment=f"projects/{project_id}/regions/{location_id}/networkAttachments/{network_attachment_id}",
    )

    try:
        request = memorystore_v1beta.StartMigrationRequest(
            name=name,
            self_managed_source=self_managed_source,
        )
        operation = client.start_migration(request=request)
        print("Waiting for the migration operation to complete...")
        response = operation.result()
        print(f"Migration completed successfully for instance: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to start migration for project_id={project_id} "
            f"location_id={location_id} instance_id={instance_id} "
            f"network_attachment_id={network_attachment_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_start_migration]