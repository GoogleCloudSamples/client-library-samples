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

# [START monitoring_v3_metricservice_metricdescriptors_list]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3


def list_metric_descriptors(project_id: str) -> None:
    """Lists custom metric descriptors in a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = monitoring_v3.MetricServiceClient()
    name = f"projects/{project_id}"
    request = monitoring_v3.ListMetricDescriptorsRequest(
        name=name,
        filter='metric.type = starts_with("custom.googleapis.com/")',
    )

    try:
        metric_descriptors = client.list_metric_descriptors(request=request)
        for descriptor in metric_descriptors:
            print(f"Resource ID: {descriptor.name}")
            print(f"Description: {descriptor.description}")
            print(f"Metric Kind: {descriptor.metric_kind}")
            print(f"Type: {descriptor.type}")
            print(f"Value Type: {descriptor.value_type}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list metric descriptors for project '{project_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END monitoring_v3_metricservice_metricdescriptors_list]