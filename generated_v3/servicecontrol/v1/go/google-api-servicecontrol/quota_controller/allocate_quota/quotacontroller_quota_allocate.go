// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START servicecontrol_v1_quotacontroller_allocate_quota]

import (
	"context"
	"fmt"
	"io"

	servicecontrol "cloud.google.com/go/servicecontrol/apiv1"
	"cloud.google.com/go/servicecontrol/apiv1/servicecontrolpb"
)

// allocateQuota allocates quota against a managed service for a consumer project.
func allocateQuota(ctx context.Context, w io.Writer, projectID string, serviceName string) error {
	allocateOperation := &servicecontrolpb.QuotaOperation{
		OperationId: "10000000-0000-0000-0000-000000000001",
		ConsumerId:  fmt.Sprintf("project:%s", projectID),
		QuotaMode:   servicecontrolpb.QuotaOperation_NORMAL,
		MethodName:  "google.example.service.v1.ExampleService.ExampleMethod",
	}

	client, err := servicecontrol.NewQuotaControllerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating QuotaControllerClient: %w", err)
	}
	defer client.Close()

	req := &servicecontrolpb.AllocateQuotaRequest{
		ServiceName:       serviceName,
		AllocateOperation: allocateOperation,
	}

	resp, err := client.AllocateQuota(ctx, req)
	if err != nil {
		return fmt.Errorf("allocating quota for service %q in project %q: %w", serviceName, projectID, err)
	}

	fmt.Fprintf(w, "Allocated quota for operation: %s\n", resp.GetOperationId())
	return nil
}

// [END servicecontrol_v1_quotacontroller_allocate_quota]