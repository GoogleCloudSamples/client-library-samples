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

# [START migrationcenter_v1_migrationcenter_report_delete]
import sys

import google.api_core.exceptions
from google.cloud import migrationcenter_v1

client = migrationcenter_v1.MigrationCenterClient()


def delete_report(
    project_id: str, location_id: str, report_config_id: str, report_id: str
) -> None:
    """Use the delete_report method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Migration Center report is located.
        report_config_id: The ID of the parent report configuration.
        report_id: The ID of the report to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/reportConfigs/{report_config_id}/reports/{report_id}"
    )

    try:
        operation = client.delete_report(name=name)
        operation.result()
        print(f"Deleted report: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteReport request failed for report {report_id} "
            f"in report configuration {report_config_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END migrationcenter_v1_migrationcenter_report_delete]