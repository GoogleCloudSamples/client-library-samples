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

# [START storageinsights_v1_storageinsights_reportconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import storageinsights_v1

client = storageinsights_v1.StorageInsightsClient()


def get_report_config(
    project_id: str, location_id: str, report_config_id: str
) -> None:
    """Retrieve details of an existing Storage Insights report configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region of the ReportConfig.
        report_config_id: The resource ID of the ReportConfig to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/reportConfigs/{report_config_id}"

    try:
        response = client.get_report_config(name=name)
        print(f"Resource ID: {response.name}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get report config (project_id={project_id}, location_id={location_id}, report_config_id={report_config_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END storageinsights_v1_storageinsights_reportconfig_get]