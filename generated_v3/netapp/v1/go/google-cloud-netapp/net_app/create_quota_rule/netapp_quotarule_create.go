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

// [START netapp_v1_netapp_quotarule_create]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// createQuotaRule creates a default user quota rule for an existing NetApp volume.
func createQuotaRule(ctx context.Context, w io.Writer, quotaRuleID string, projectID string, locationID string, volumeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/volumes/%s", projectID, locationID, volumeID)
	quotaRule := &netapppb.QuotaRule{
		Type:         netapppb.QuotaRule_DEFAULT_USER_QUOTA,
		DiskLimitMib: 1024,
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.CreateQuotaRuleRequest{
		Parent:      parent,
		QuotaRuleId: quotaRuleID,
		QuotaRule:   quotaRule,
	}

	op, err := client.CreateQuotaRule(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateQuotaRule failed: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created quota rule: %s\n", response.GetName())

	return nil
}

// [END netapp_v1_netapp_quotarule_create]