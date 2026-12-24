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

# [START monitoring_v1_metricsscopes_metricsscopesbymonitoredproject_list]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_metrics_scope_v1

client = monitoring_metrics_scope_v1.MetricsScopesClient()


def list_metrics_scopes_by_monitored_project(project_id: str) -> None:
    """List metrics scopes that monitor the specified project.

    Args:
        project_id: The Google Cloud project ID of the monitored project.
    """
    monitored_resource_container = f"projects/{project_id}"

    request = (
        monitoring_metrics_scope_v1.ListMetricsScopesByMonitoredProjectRequest(
            monitored_resource_container=monitored_resource_container,
        )
    )

    try:
        response = client.list_metrics_scopes_by_monitored_project(
            request=request
        )
        for metrics_scope in response.metrics_scopes:
            print(f"Metrics scope: {metrics_scope.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: ListMetricsScopesByMonitoredProject request failed for"
            f" monitored resource container {monitored_resource_container}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v1_metricsscopes_metricsscopesbymonitoredproject_list]