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

# [START vmmigration_v1_vmmigration_sources_list]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1

client = vmmigration_v1.VmMigrationClient()


def list_sources(project_id: str, location_id: str) -> None:
    """Lists migration sources in a specific project and location.

    Args:
        project_id: The Google Cloud project ID containing the migration sources.
        location_id: The Google Cloud region or location for the migration sources.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_sources(parent=parent)
        for source in response:
            print(f"Source name: {source.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListSources request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_sources_list]