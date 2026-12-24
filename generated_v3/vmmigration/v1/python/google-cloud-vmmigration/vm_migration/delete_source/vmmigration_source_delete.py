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

# [START vmmigration_v1_vmmigration_source_delete]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1

client = vmmigration_v1.VmMigrationClient()


def delete_source(project_id: str, location_id: str, source_id: str) -> None:
    """Deletes a migration source.

    Args:
        project_id: The Google Cloud project ID hosting the migration source.
        location_id: The Google Cloud region where the source is located.
        source_id: The identifier of the source to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/sources/{source_id}"

    try:
        operation = client.delete_source(name=name)
        operation.result()
        print(f"Deleted source: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the source exists and that the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteSource request failed for source {source_id} in location "
            f"{location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_source_delete]