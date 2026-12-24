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

# [START memorystore_v1_memorystore_start_migration]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def start_migration(
    project_id: str, location_id: str, instance_id: str, network_attachment_id: str
) -> None:
    """Starts a migration from a self-managed instance to a Memorystore instance.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region where the instance resides (for example, 'us-central1').
        instance_id: ID of the target Memorystore instance (for example, 'example-instance-id').
        network_attachment_id: ID of the Compute Engine Network Attachment used to connect to the source instance.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    self_managed_source = memorystore_v1.SelfManagedSource(
        ip_address="10.10.0.2",
        port=6379,
        network_attachment=f"projects/{project_id}/regions/{location_id}/networkAttachments/{network_attachment_id}",
    )

    request = memorystore_v1.StartMigrationRequest(
        name=name,
        self_managed_source=self_managed_source,
    )

    try:
        operation = client.start_migration(request=request)
        print(f"Waiting for migration operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to start migration for project={project_id} location={location_id} instance={instance_id} network_attachment={network_attachment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_start_migration]