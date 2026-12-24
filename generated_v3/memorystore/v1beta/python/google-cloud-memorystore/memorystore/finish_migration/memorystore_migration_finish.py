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

# [START memorystore_v1beta_memorystore_finish_migration]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient(transport="rest")


def finish_migration(project_id: str, location_id: str, instance_id: str) -> None:
    """Completes the migration process for a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        instance_id: The caller-chosen ID of the Memorystore instance to finalize migration on (for example, 'example-instance').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        # FinishMigration is a long-running operation; wait for the result.
        operation = client.finish_migration(name=name)
        response = operation.result()
        print(f"Finished migration for instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to finish migration for project_id={project_id}, "
            f"location_id={location_id}, instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_finish_migration]