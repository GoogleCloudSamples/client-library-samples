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

# [START vmmigration_v1_vmmigration_diskmigrationjobs_list]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1


def list_disk_migration_jobs(
    project_id: str, location_id: str, source_id: str
) -> None:
    """List disk migration jobs for a source.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location.
        source_id: The identifier of the Source resource.
    """
    client = vmmigration_v1.VmMigrationClient()
    parent = f"projects/{project_id}/locations/{location_id}/sources/{source_id}"

    request = vmmigration_v1.ListDiskMigrationJobsRequest(
        parent=parent,
    )

    try:
        response = client.list_disk_migration_jobs(request=request)
        found_jobs = False
        for job in response:
            found_jobs = True
            print(f"Disk migration job name: {job.name}")
            print(f"State: {job.state.name}")
        if not found_jobs:
            print("No disk migration jobs found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDiskMigrationJobs request failed for source {source_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END vmmigration_v1_vmmigration_diskmigrationjobs_list]