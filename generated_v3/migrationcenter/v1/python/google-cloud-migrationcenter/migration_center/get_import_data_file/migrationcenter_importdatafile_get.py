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

# [START migrationcenter_v1_migrationcenter_importdatafile_get]
import sys

import google.api_core.exceptions
from google.cloud import migrationcenter_v1

client = migrationcenter_v1.MigrationCenterClient()


def get_import_data_file(
    project_id: str,
    location_id: str,
    import_job_id: str,
    import_data_file_id: str,
) -> None:
    """Retrieve details of an import data file in Migration Center.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Google Cloud region where the Migration Center resources are located.
        import_job_id: The ID of the parent import job.
        import_data_file_id: The ID of the import data file to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"importJobs/{import_job_id}/importDataFiles/{import_data_file_id}"
    )

    request = migrationcenter_v1.GetImportDataFileRequest(
        name=name,
    )

    try:
        response = client.get_import_data_file(request=request)
        print(f"Resource name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Format: {response.format.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get import data file {import_data_file_id} in "
            f"project {project_id}, location {location_id}, import job {import_job_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END migrationcenter_v1_migrationcenter_importdatafile_get]