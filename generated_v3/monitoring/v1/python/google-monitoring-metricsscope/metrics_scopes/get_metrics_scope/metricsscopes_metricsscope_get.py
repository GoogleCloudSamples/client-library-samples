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

# [START monitoring_v1_metricsscopes_metricsscope_get]
import sys

from google.api_core import exceptions
from google.cloud import monitoring_metrics_scope_v1

client = monitoring_metrics_scope_v1.MetricsScopesClient()


def get_metrics_scope(project_id: str) -> None:
    """Retrieves a metrics scope for a specified project.

    Args:
        project_id: The Google Cloud project ID of the scoping project.
    """
    name = f"locations/global/metricsScopes/{project_id}"

    request = monitoring_metrics_scope_v1.GetMetricsScopeRequest(name=name)

    try:
        response = client.get_metrics_scope(request=request)
        print(f"Retrieved metrics scope: {response.name}")
        for monitored_project in response.monitored_projects:
            print(f"Monitored project: {monitored_project.name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the scoping project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetMetricsScope request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v1_metricsscopes_metricsscope_get]