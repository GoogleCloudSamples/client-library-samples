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

# [START migrationcenter_v1_migrationcenter_reportconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import migrationcenter_v1

client = migrationcenter_v1.MigrationCenterClient()


def get_report_config(
    project_id: str, location_id: str, report_config_id: str
) -> None:
    """Gets a Migration Center report configuration.

    Args:
        project_id: Google Cloud project ID where the ReportConfig is located.
        location_id: Google Cloud region where the ReportConfig is located.
        report_config_id: The user-specified ID of the ReportConfig to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/reportConfigs/{report_config_id}"

    request = migrationcenter_v1.GetReportConfigRequest(
        name=name,
    )

    try:
        response = client.get_report_config(request=request)
        print(f"Retrieved report configuration: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: Report configuration not found (project_id={project_id}, location_id={location_id}, report_config_id={report_config_id}): {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: API call failed (project_id={project_id}, location_id={location_id}, report_config_id={report_config_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END migrationcenter_v1_migrationcenter_reportconfig_get]