-- Store transaction_date with time zone, like customers.created_at and accounts.created_at.
-- Existing values were saved in UTC (server time zone), so they are converted as UTC.
ALTER TABLE public.transactions
    ALTER COLUMN transaction_date TYPE TIMESTAMP WITH TIME ZONE
    USING transaction_date AT TIME ZONE 'UTC';
