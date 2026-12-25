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

# [START cloudtrace_v1_traceservice_trace_get]
import sys

import google.api_core.exceptions
from google.cloud import trace_v1


def get_trace(project_id: str, trace_id: str) -> None:
    """Retrieves a specific trace by its ID from Cloud Trace.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        trace_id: Globally unique identifier for the trace, formatted as a
            32-character hexadecimal string (for example,
            '382d4f4c6b7bb2f4a972559d9085001d').
    """
    client = trace_v1.TraceServiceClient()

    request = trace_v1.GetTraceRequest(
        project_id=project_id,
        trace_id=trace_id,
    )

    try:
        response = client.get_trace(request=request)
        print(f"Trace ID: {response.trace_id}")
        print(f"Project ID: {response.project_id}")
        print(f"Span count: {len(response.spans)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: Trace not found for project_id={project_id}, trace_id={trace_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: GetTrace failed for project_id={project_id}, trace_id={trace_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END cloudtrace_v1_traceservice_trace_get]