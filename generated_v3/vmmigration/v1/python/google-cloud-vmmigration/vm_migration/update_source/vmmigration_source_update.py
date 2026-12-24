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

# [START vmmigration_v1_vmmigration_source_update]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1
from google.protobuf import field_mask_pb2

client = vmmigration_v1.VmMigrationClient()


def update_source(project_id: str, location_id: str, source_id: str) -> None:
    """Use the update_source method

    Args:
        project_id: The ID of the Google Cloud project hosting the migration source.
        location_id: The Google Cloud location/region of the migration source.
        source_id: The ID of the migration source to update.
    """
    source_name = (
        f"projects/{project_id}/locations/{location_id}/sources/{source_id}"
    )
    source = vmmigration_v1.Source(
        name=source_name,
        description="Updated description of the source",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_source(
            source=source,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated source: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the source exists and the source ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateSource failed for source {source_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_source_update]