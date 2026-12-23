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

# [START storageinsights_v1_storageinsights_reportconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import storageinsights_v1

client = storageinsights_v1.StorageInsightsClient()


def list_report_configs(project_id: str, location_id: str) -> None:
    """Lists Storage Insights report configurations in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location identifier (for example, "us-central1").
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = storageinsights_v1.ListReportConfigsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_report_configs(request=request)
        for report_config in page_result:
            print(f"Name: {report_config.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list report configurations for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END storageinsights_v1_storageinsights_reportconfigs_list]