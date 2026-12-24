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

# [START memorystore_v1_memorystore_finish_migration]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def finish_migration(project_id: str, location_id: str, instance_id: str) -> None:
    """Finalizes the migration of a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the instance is located (for example, 'us-central1').
        instance_id: ID of the instance (for example, 'example-instance-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = memorystore_v1.FinishMigrationRequest(
        name=name,
    )

    try:
        # FinishMigration is a long-running operation; wait for it to complete.
        operation = client.finish_migration(request=request)
        response = operation.result()
        print(f"Resource ID: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: finish_migration failed for project={project_id} "
            f"location={location_id} instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_finish_migration]