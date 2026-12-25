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

# [START monitoring_v3_uptimecheckservice_uptimecheckconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.UptimeCheckServiceClient()


def list_uptime_check_configs(project_id: str) -> None:
    """Lists uptime check configurations in a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}"

    try:
        request = monitoring_v3.ListUptimeCheckConfigsRequest(parent=parent)
        page_result = client.list_uptime_check_configs(request=request)
        for config in page_result:
            print(f"Uptime check config: {config.display_name} ({config.name})")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Verify that the caller has permissions to view uptime checks: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListUptimeCheckConfigs request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v3_uptimecheckservice_uptimecheckconfigs_list]