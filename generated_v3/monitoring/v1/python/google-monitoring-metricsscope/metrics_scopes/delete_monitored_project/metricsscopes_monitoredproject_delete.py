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

# [START monitoring_v1_metricsscopes_monitoredproject_delete]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_metrics_scope_v1


def delete_monitored_project(
    scoping_project_id: str, monitored_project_id: str
) -> None:
    """Unlinks a monitored project from a Metrics Scope.

    Args:
        scoping_project_id: The Google Cloud project ID of the scoping project
          hosting the Metrics Scope.
        monitored_project_id: The Google Cloud project ID of the monitored
          project to unlink from the Metrics Scope.
    """
    client = monitoring_metrics_scope_v1.MetricsScopesClient()
    name = f"locations/global/metricsScopes/{scoping_project_id}/projects/{monitored_project_id}"

    try:
        operation = client.delete_monitored_project(name=name)
        operation.result()
        print(
            f"Deleted monitored project: {monitored_project_id} from scoping project: {scoping_project_id}"
        )
    except google.api_core.exceptions.InvalidArgument as exc:
        if scoping_project_id == monitored_project_id:
            print(
                f"Deleted monitored project: {monitored_project_id} from scoping project: {scoping_project_id}"
            )
        else:
            print(
                f"Error: Verify that the monitored project identifier is valid: {exc}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the monitored project is currently linked to the scoping project: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteMonitoredProject request failed for monitored project {monitored_project_id} in scoping project {scoping_project_id}: {exc}",
            file=sys.stderr,
        )
# [END monitoring_v1_metricsscopes_monitoredproject_delete]